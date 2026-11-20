"""Assemble one complete platform initialization script for a SQL client."""

import argparse
import gzip
import shutil
from pathlib import Path


MARKER = b"-- @include kingcmaioa_visual_map.sql.gz"


def assemble(source, output):
    archive = source.with_name("kingcmaioa_visual_map.sql.gz")
    with source.open("rb") as base, gzip.open(archive, "rb") as maps:
        result = output.open("xb")
        try:
            with result:
                included = False
                for line in base:
                    if line.rstrip(b"\r\n") != MARKER:
                        result.write(line)
                        continue
                    if included:
                        raise ValueError("duplicate map include in the base SQL")
                    shutil.copyfileobj(maps, result)
                    included = True
                if not included:
                    raise ValueError("missing map include in the base SQL")
        except BaseException:
            output.unlink()
            raise


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path, help="base SQL file for the chosen database and variant")
    parser.add_argument("output", type=Path, help="new SQL file to create")
    args = parser.parse_args()
    try:
        assemble(args.source, args.output)
    except (OSError, EOFError, ValueError) as exc:
        parser.exit(1, f"{parser.prog}: {exc}\n")
